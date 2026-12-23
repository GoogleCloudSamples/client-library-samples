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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_instance_get]
import com.google.cloud.securesourcemanager.v1.Instance;
import com.google.cloud.securesourcemanager.v1.InstanceName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class GetInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    getInstance(projectId, locationId, instanceId);
  }

  public static void getInstance(String projectId, String locationId, String instanceId) throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      Instance instance = client.getInstance(name);
      System.out.println("Instance retrieved: " + instance.getName());
      System.out.println("State: " + instance.getState());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_instance_get]