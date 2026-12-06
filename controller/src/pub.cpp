#include <chrono>
#include <memory>
#include <string>

#include "rclcpp/rclcpp.hpp"
#include "geometry_msgs/msg/twist.hpp"
#include "sensor_msgs/msg/joy.hpp"

using namespace std::chrono_literals;

/* This example creates a subclass of Node and uses a fancy C++11 lambda
* function to shorten the callback syntax, at the expense of making the
* code somewhat more difficult to understand at first glance. */

class Controller : public rclcpp::Node
{
public:
  Controller()
  : Node("controller"), count_(0)
  {
    publisher_ = this->create_publisher<geometry_msgs::msg::Twist>("/cmd_vel", 10);
    auto timer_callback =
      [this]() -> void {
        auto message = geometry_msgs::msg::Twist();
        message.linear.x = this->x_;
        message.linear.y = this->y_;
        message.linear.z = this->depth_;
        message.angular.z = this->yaw_;
        RCLCPP_INFO(this->get_logger(), "x=%.2f y=%.2f yaw=%.2f",
          message.linear.x, message.linear.y, message.angular.z);
        this->publisher_->publish(message);
      };
    timer_ = this->create_wall_timer(500ms, timer_callback);
    subscription_ = this->create_subscription<sensor_msgs::msg::Joy>(
      "/joy", 10,
      [this](const sensor_msgs::msg::Joy::SharedPtr msg) {
        if (msg->axes.size() < 6 || msg->buttons.size() < 11) {
          return;
        }
        this->x_ = msg->axes[1];
        this->y_ = msg->axes[0];
        this->yaw_ = msg->axes[3];
        this->depth_ = msg->buttons[9]*-1+msg->buttons[10];
      });
  }

private:
  rclcpp::TimerBase::SharedPtr timer_;
  rclcpp::Publisher<geometry_msgs::msg::Twist>::SharedPtr publisher_;
  rclcpp::Subscription<sensor_msgs::msg::Joy>::SharedPtr subscription_;
  size_t count_;
  double x_ = 0.0;
  double y_ = 0.0;
  double yaw_ = 0.0;
  double depth_ = 0.0;
};

int main(int argc, char * argv[])
{
  rclcpp::init(argc, argv);
  rclcpp::spin(std::make_shared<Controller>());
  rclcpp::shutdown();
  return 0;
}