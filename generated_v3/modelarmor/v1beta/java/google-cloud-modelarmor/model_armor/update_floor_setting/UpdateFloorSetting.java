// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.modelarmor.v1beta;

// [START modelarmor_v1beta_modelarmor_floorsetting_update]
import com.google.cloud.modelarmor.v1beta.FloorSetting;
import com.google.cloud.modelarmor.v1beta.ModelArmorClient;
import com.google.protobuf.FieldMask;

public class UpdateFloorSetting {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Location is typically 'global' for floor settings.
    String locationId = "global";
    updateFloorSetting(projectId, locationId);
  }

  public static void updateFloorSetting(String projectId, String locationId) throws Exception {
    try (ModelArmorClient client = ModelArmorClient.create()) {
      FloorSetting floorSetting =
          FloorSetting.newBuilder()
              .setName(
                  String.format("projects/%s/locations/%s/floorSetting", projectId, locationId))
              .setEnableFloorSettingEnforcement(false)
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("enable_floor_setting_enforcement").build();

      FloorSetting response = client.updateFloorSetting(floorSetting, updateMask);
      System.out.println("Updated floor setting: " + response.getName());
    }
  }
}
// [END modelarmor_v1beta_modelarmor_floorsetting_update]