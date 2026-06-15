import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class StaffTimetableScreen extends StatelessWidget {
  const StaffTimetableScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final slots = Mock.staffSchedule();
    return FeatureScaffold(
      title: 'My Timetable',
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 12, 20, 28),
        children: [
          SoftCard(
            color: AppColors.primarySoft,
            child: Row(
              children: const [
                Icon(Icons.calendar_today_outlined, color: AppColors.primary),
                SizedBox(width: 12),
                Text('Monday, 15 June 2026',
                    style: TextStyle(color: AppColors.primaryDark, fontWeight: FontWeight.w700)),
              ],
            ),
          ),
          const SizedBox(height: 16),
          ...slots.map((s) => Padding(
                padding: const EdgeInsets.only(bottom: 12),
                child: SoftCard(
                  child: Row(
                    children: [
                      SizedBox(
                        width: 60,
                        child: Column(
                          children: [
                            Text(s.time.split('–').first.trim(),
                                style: const TextStyle(fontWeight: FontWeight.w800, fontSize: 13)),
                            Text(s.time.split('–').last.trim(),
                                style: const TextStyle(color: AppColors.inkSoft, fontSize: 11)),
                          ],
                        ),
                      ),
                      Container(width: 4, height: 46, margin: const EdgeInsets.symmetric(horizontal: 12),
                          decoration: BoxDecoration(color: s.color, borderRadius: BorderRadius.circular(4))),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(s.subject, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                            const SizedBox(height: 3),
                            Text('${s.teacher} · ${s.room}',
                                style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                          ],
                        ),
                      ),
                    ],
                  ),
                ),
              )),
        ],
      ),
    );
  }
}
