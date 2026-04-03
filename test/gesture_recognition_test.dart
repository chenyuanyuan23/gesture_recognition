import 'package:gesture_recognition/point.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  group('Point', () {
    test('构造与属性', () {
      final p = Point(x: 1.5, y: 2.5, position: 0);
      expect(p.x, 1.5);
      expect(p.y, 2.5);
      expect(p.position, 0);
      expect(p.isSelect, false);
    });
  });
}
