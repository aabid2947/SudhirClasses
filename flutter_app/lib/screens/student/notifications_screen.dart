import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class NotificationsScreen extends StatelessWidget {
  final bool embedded;
  const NotificationsScreen({super.key, this.embedded = false});

  @override
  Widget build(BuildContext context) {
    final list = ListView.separated(
      padding: EdgeInsets.fromLTRB(20, embedded ? 4 : 12, 20, 28),
      itemCount: Mock.notifications.length,
      separatorBuilder: (_, __) => const SizedBox(height: 12),
      itemBuilder: (_, i) {
        final n = Mock.notifications[i];
        return SoftCard(
          child: Row(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Container(
                width: 44,
                height: 44,
                decoration: BoxDecoration(
                  color: n.color.withOpacity(0.12),
                  borderRadius: BorderRadius.circular(14),
                ),
                child: Icon(n.icon, color: n.color, size: 22),
              ),
              const SizedBox(width: 14),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        Expanded(
                          child: Text(n.title,
                              style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                        ),
                        Text(n.time, style: const TextStyle(color: AppColors.inkSoft, fontSize: 11.5)),
                      ],
                    ),
                    const SizedBox(height: 4),
                    Text(n.body,
                        style: const TextStyle(color: AppColors.inkSoft, fontSize: 13, height: 1.35)),
                  ],
                ),
              ),
            ],
          ),
        );
      },
    );

    if (embedded) {
      return Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Padding(
            padding: const EdgeInsets.fromLTRB(20, 16, 20, 8),
            child: Text('Notifications',
                style: Theme.of(context).textTheme.headlineSmall?.copyWith(fontWeight: FontWeight.w800)),
          ),
          Expanded(child: list),
        ],
      );
    }
    return FeatureScaffold(title: 'Notifications', body: list);
  }
}
