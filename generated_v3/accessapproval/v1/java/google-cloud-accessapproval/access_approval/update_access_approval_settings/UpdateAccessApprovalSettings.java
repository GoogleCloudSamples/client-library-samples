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

package com.google.cloud.accessapproval.v1;

// [START accessapproval_v1_accessapproval_accessapprovalsettings_update]
import com.google.cloud.accessapproval.v1.AccessApprovalAdminClient;
import com.google.cloud.accessapproval.v1.AccessApprovalSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAccessApprovalSettings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    updateAccessApprovalSettings(projectId);
  }

  public static void updateAccessApprovalSettings(String projectId) throws Exception {
    try (AccessApprovalAdminClient client = AccessApprovalAdminClient.create()) {
      AccessApprovalSettings settings =
          AccessApprovalSettings.newBuilder()
              .setName(String.format("projects/%s/accessApprovalSettings", projectId))
              .addNotificationEmails("example-user@example.com")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("notification_emails").build();

      AccessApprovalSettings response = client.updateAccessApprovalSettings(settings, updateMask);
      System.out.println("Updated settings for: " + response.getName());
    }
  }
}
// [END accessapproval_v1_accessapproval_accessapprovalsettings_update]