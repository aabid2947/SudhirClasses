import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class MastersScreen extends StatelessWidget {
  const MastersScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      children: [
        Text('Masters',
            style: Theme.of(context).textTheme.headlineSmall?.copyWith(fontWeight: FontWeight.w800)),
        const SizedBox(height: 4),
        const Text('Manage core academic data',
            style: TextStyle(color: AppColors.inkSoft, fontSize: 13)),
        const SizedBox(height: 18),
        GridView.builder(
          shrinkWrap: true,
          physics: const NeverScrollableScrollPhysics(),
          itemCount: Mock.masters.length,
          gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
            crossAxisCount: 2,
            mainAxisSpacing: 12,
            crossAxisSpacing: 12,
            childAspectRatio: 1.55,
          ),
          itemBuilder: (_, i) {
            final m = Mock.masters[i];
            return SoftCard(
              onTap: () => demoToast(context, 'Manage ${m.name}'),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Row(
                    children: [
                      Container(
                        width: 42,
                        height: 42,
                        decoration: BoxDecoration(
                            color: m.color.withOpacity(0.12), borderRadius: BorderRadius.circular(13)),
                        child: Icon(m.icon, color: m.color, size: 22),
                      ),
                      const Spacer(),
                      Text('${m.count}',
                          style: TextStyle(color: m.color, fontWeight: FontWeight.w800, fontSize: 20)),
                    ],
                  ),
                  const Spacer(),
                  Text(m.name, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                  const SizedBox(height: 2),
                  const Text('Tap to manage', style: TextStyle(color: AppColors.inkSoft, fontSize: 11.5)),
                ],
              ),
            );
          },
        ),
      ],
    );
  }
}
