import 'package:flutter/material.dart';

enum UserRole { student, staff, admin }

class AppUser {
  final String name;
  final String subtitle; // class / designation
  final UserRole role;
  final String avatarInitials;
  const AppUser({
    required this.name,
    required this.subtitle,
    required this.role,
    required this.avatarInitials,
  });
}

class FeatureItem {
  final String label;
  final IconData icon;
  final List<Color> gradient;
  final Widget Function() builder;
  const FeatureItem(this.label, this.icon, this.gradient, this.builder);
}

class SubjectInfo {
  final String name;
  final String teacher;
  final double progress; // 0..1
  final IconData icon;
  final Color color;
  const SubjectInfo(this.name, this.teacher, this.progress, this.icon, this.color);
}

class MarkEntry {
  final String subject;
  final int marks;
  final int total;
  const MarkEntry(this.subject, this.marks, this.total);
  double get pct => marks / total;
}

class AttendanceDay {
  final DateTime date;
  final bool present;
  const AttendanceDay(this.date, this.present);
}

class FeeInstallment {
  final String label;
  final double amount;
  final DateTime due;
  final bool paid;
  const FeeInstallment(this.label, this.amount, this.due, this.paid);
}

class HomeworkItem {
  final String subject;
  final String title;
  final DateTime due;
  final bool done;
  final Color color;
  const HomeworkItem(this.subject, this.title, this.due, this.done, this.color);
}

class QuestionPaper {
  final String title;
  final String subject;
  final String exam;
  final String size;
  const QuestionPaper(this.title, this.subject, this.exam, this.size);
}

class TimetableSlot {
  final String time;
  final String subject;
  final String teacher;
  final String room;
  final Color color;
  const TimetableSlot(this.time, this.subject, this.teacher, this.room, this.color);
}

class ExamItem {
  final String subject;
  final DateTime date;
  final String time;
  const ExamItem(this.subject, this.date, this.time);
}

class NotificationItem {
  final String title;
  final String body;
  final String time;
  final IconData icon;
  final Color color;
  const NotificationItem(this.title, this.body, this.time, this.icon, this.color);
}

class ForumPost {
  final String author;
  final String role;
  final String message;
  final String time;
  final int replies;
  final int likes;
  const ForumPost(this.author, this.role, this.message, this.time, this.replies, this.likes);
}

class StudentRow {
  final String name;
  final String roll;
  bool present;
  StudentRow(this.name, this.roll, {this.present = true});
}

class Enquiry {
  final String name;
  final String course;
  final String phone;
  final String status; // New / Follow-up / Converted
  final String time;
  const Enquiry(this.name, this.course, this.phone, this.status, this.time);
}

class MasterCategory {
  final String name;
  final IconData icon;
  final int count;
  final Color color;
  const MasterCategory(this.name, this.icon, this.count, this.color);
}
