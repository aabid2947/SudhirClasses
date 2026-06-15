import 'package:flutter/material.dart';
import '../theme/app_theme.dart';
import 'models.dart';

/// All demo content lives here. No network — this is a UI/UX demo.
class Mock {
  static const student = AppUser(
    name: 'Aarav Sharma',
    subtitle: 'Class XII · Science · Batch A',
    role: UserRole.student,
    avatarInitials: 'AS',
  );
  static const staff = AppUser(
    name: 'Meera Joshi',
    subtitle: 'Faculty · Mathematics',
    role: UserRole.staff,
    avatarInitials: 'MJ',
  );
  static const admin = AppUser(
    name: 'Sudhir Deshmukh',
    subtitle: 'Administrator',
    role: UserRole.admin,
    avatarInitials: 'SD',
  );

  static const subjects = <SubjectInfo>[
    SubjectInfo('Physics', 'Dr. R. Kulkarni', 0.78, Icons.science_outlined, AppColors.blue),
    SubjectInfo('Chemistry', 'Mrs. S. Pawar', 0.64, Icons.biotech_outlined, AppColors.teal),
    SubjectInfo('Mathematics', 'Mr. A. Patil', 0.91, Icons.functions_outlined, AppColors.violet),
    SubjectInfo('Biology', 'Dr. N. Rao', 0.55, Icons.eco_outlined, AppColors.green),
    SubjectInfo('English', 'Ms. L. Fernandes', 0.83, Icons.menu_book_outlined, AppColors.amber),
  ];

  static const marks = <MarkEntry>[
    MarkEntry('Physics', 82, 100),
    MarkEntry('Chemistry', 74, 100),
    MarkEntry('Maths', 95, 100),
    MarkEntry('Biology', 68, 100),
    MarkEntry('English', 88, 100),
  ];

  // Monthly attendance — 30 day window.
  static List<AttendanceDay> attendance() {
    final base = DateTime(2026, 6, 1);
    const absent = {3, 9, 16, 23};
    return List.generate(30, (i) {
      final d = base.add(Duration(days: i));
      final weekend = d.weekday == DateTime.sunday;
      return AttendanceDay(d, !weekend && !absent.contains(i + 1));
    });
  }

  static List<FeeInstallment> installments() => [
        FeeInstallment('Admission Fee', 15000, DateTime(2025, 6, 10), true),
        FeeInstallment('Term I', 18000, DateTime(2025, 9, 5), true),
        FeeInstallment('Term II', 18000, DateTime(2026, 1, 5), true),
        FeeInstallment('Term III', 18000, DateTime(2026, 7, 5), false),
        FeeInstallment('Exam & Material', 6000, DateTime(2026, 8, 1), false),
      ];

  static List<HomeworkItem> homework() => [
        HomeworkItem('Physics', 'Rotational dynamics — Q1 to Q12', DateTime(2026, 6, 17), false, AppColors.blue),
        HomeworkItem('Maths', 'Definite integrals worksheet', DateTime(2026, 6, 16), false, AppColors.violet),
        HomeworkItem('Chemistry', 'Electrochemistry numericals', DateTime(2026, 6, 18), false, AppColors.teal),
        HomeworkItem('English', 'Essay: Technology & Society', DateTime(2026, 6, 14), true, AppColors.amber),
        HomeworkItem('Biology', 'Diagram: Human heart', DateTime(2026, 6, 13), true, AppColors.green),
      ];

  static const papers = <QuestionPaper>[
    QuestionPaper('Physics — Prelim 2026', 'Physics', 'Preliminary', '1.2 MB'),
    QuestionPaper('Maths — Unit Test III', 'Mathematics', 'Unit Test', '840 KB'),
    QuestionPaper('Chemistry — Midterm', 'Chemistry', 'Midterm', '1.0 MB'),
    QuestionPaper('Biology — Practice Set', 'Biology', 'Practice', '660 KB'),
    QuestionPaper('English — Board Pattern', 'English', 'Board', '720 KB'),
  ];

  static List<TimetableSlot> timetable() => const [
        TimetableSlot('08:00 – 09:00', 'Physics', 'Dr. R. Kulkarni', 'Lab 1', AppColors.blue),
        TimetableSlot('09:10 – 10:10', 'Mathematics', 'Mr. A. Patil', 'Room 204', AppColors.violet),
        TimetableSlot('10:30 – 11:30', 'Chemistry', 'Mrs. S. Pawar', 'Lab 2', AppColors.teal),
        TimetableSlot('11:40 – 12:40', 'English', 'Ms. L. Fernandes', 'Room 110', AppColors.amber),
        TimetableSlot('01:30 – 02:30', 'Biology', 'Dr. N. Rao', 'Room 301', AppColors.green),
      ];

  static List<ExamItem> exams() => [
        ExamItem('Physics', DateTime(2026, 6, 22), '10:00 AM – 1:00 PM'),
        ExamItem('Chemistry', DateTime(2026, 6, 24), '10:00 AM – 1:00 PM'),
        ExamItem('Mathematics', DateTime(2026, 6, 26), '10:00 AM – 1:00 PM'),
        ExamItem('Biology', DateTime(2026, 6, 28), '10:00 AM – 1:00 PM'),
        ExamItem('English', DateTime(2026, 6, 30), '10:00 AM – 1:00 PM'),
      ];

  static const notifications = <NotificationItem>[
    NotificationItem('Fee reminder', 'Term III installment is due on 5 July 2026.', '2h ago',
        Icons.payments_outlined, AppColors.accent),
    NotificationItem('Prelim timetable out', 'Preliminary exams begin 22 June. Check the schedule.',
        '5h ago', Icons.event_note_outlined, AppColors.blue),
    NotificationItem('Holiday', 'Centre closed on 21 June for maintenance.', '1d ago',
        Icons.beach_access_outlined, AppColors.teal),
    NotificationItem('New question paper', 'Physics Prelim 2026 paper is now available.', '2d ago',
        Icons.description_outlined, AppColors.violet),
    NotificationItem('Result published', 'Unit Test III marks have been published.', '3d ago',
        Icons.emoji_events_outlined, AppColors.amber),
  ];

  static const forum = <ForumPost>[
    ForumPost('Mr. A. Patil', 'Faculty', 'Doubt session on integration this Saturday 4 PM. Bring your worksheets!',
        '1h ago', 8, 23),
    ForumPost('Priya N.', 'Student', 'Can someone explain Q7 from the electrochemistry set?', '3h ago', 5, 4),
    ForumPost('Dr. R. Kulkarni', 'Faculty', 'Updated notes on rotational motion uploaded to Subjects → Physics.',
        '6h ago', 2, 17),
    ForumPost('Rahul K.', 'Student', 'Study group for prelims forming — DM me to join.', '1d ago', 12, 9),
  ];

  static List<StudentRow> classRoster() => [
        StudentRow('Aarav Sharma', '01'),
        StudentRow('Priya Nair', '02'),
        StudentRow('Rahul Kulkarni', '03'),
        StudentRow('Sneha Patil', '04', present: false),
        StudentRow('Imran Shaikh', '05'),
        StudentRow('Diya Mehta', '06'),
        StudentRow('Kabir Joshi', '07'),
        StudentRow('Ananya Rao', '08'),
        StudentRow('Vivaan Desai', '09', present: false),
        StudentRow('Ishita Verma', '10'),
        StudentRow('Arjun Pawar', '11'),
        StudentRow('Tara Iyer', '12'),
      ];

  static const enquiries = <Enquiry>[
    Enquiry('Rohan Gupta', 'NEET Crash Course', '+91 98765 43210', 'New', '20m ago'),
    Enquiry('Sakshi More', 'JEE Foundation', '+91 91234 56780', 'Follow-up', '2h ago'),
    Enquiry('Aditya Jain', 'Class XI Science', '+91 99887 76655', 'Converted', '1d ago'),
    Enquiry('Neha Kulkarni', 'CET Repeater', '+91 90909 80808', 'Follow-up', '1d ago'),
    Enquiry('Manish Patil', 'Class X Tuition', '+91 98123 45670', 'New', '2d ago'),
  ];

  static const masters = <MasterCategory>[
    MasterCategory('Batches', Icons.groups_2_outlined, 14, AppColors.blue),
    MasterCategory('Boards', Icons.account_balance_outlined, 4, AppColors.violet),
    MasterCategory('Classes', Icons.meeting_room_outlined, 9, AppColors.teal),
    MasterCategory('Mediums', Icons.translate_outlined, 3, AppColors.amber),
    MasterCategory('Subjects', Icons.menu_book_outlined, 22, AppColors.green),
    MasterCategory('Fees Plans', Icons.receipt_long_outlined, 11, AppColors.accent),
    MasterCategory('Counsellors', Icons.support_agent_outlined, 6, AppColors.blue),
    MasterCategory('Holidays', Icons.event_busy_outlined, 18, AppColors.violet),
  ];

  // Staff teaching schedule
  static List<TimetableSlot> staffSchedule() => const [
        TimetableSlot('08:00 – 09:00', 'Maths · XII-A', '32 students', 'Room 204', AppColors.violet),
        TimetableSlot('09:10 – 10:10', 'Maths · XI-B', '28 students', 'Room 110', AppColors.blue),
        TimetableSlot('11:40 – 12:40', 'Maths · XII-C', '30 students', 'Room 204', AppColors.teal),
        TimetableSlot('02:30 – 03:30', 'Doubt Clinic', 'Open session', 'Hall', AppColors.amber),
      ];
}
