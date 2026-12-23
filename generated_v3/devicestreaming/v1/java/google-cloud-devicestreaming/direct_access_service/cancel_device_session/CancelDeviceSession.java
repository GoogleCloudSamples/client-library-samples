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

package com.google.cloud.devicestreaming.v1;

// [START devicestreaming_v1_directaccessservice_devicesession_cancel]
import com.google.cloud.devicestreaming.v1.CancelDeviceSessionRequest;
import com.google.cloud.devicestreaming.v1.DirectAccessServiceClient;
import java.io.IOException;

public class CancelDeviceSession {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String deviceSessionId = "example-device_session_id";
    cancelDeviceSession(projectId, deviceSessionId);
  }

  public static void cancelDeviceSession(String projectId, String deviceSessionId)
      throws IOException {
    try (DirectAccessServiceClient client = DirectAccessServiceClient.create()) {
      String name = String.format("projects/%s/deviceSessions/%s", projectId, deviceSessionId);

      CancelDeviceSessionRequest request =
          CancelDeviceSessionRequest.newBuilder().setName(name).build();

      client.cancelDeviceSession(request);
      System.out.println("Canceled device session: " + name);
    }
  }
}
// [END devicestreaming_v1_directaccessservice_devicesession_cancel]