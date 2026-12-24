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

package com.google.cloud.managedkafka.v1;

// [START managedkafka_v1_managedkafka_acl_delete]
import com.google.cloud.managedkafka.v1.AclName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;

public class DeleteAcl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String aclId = "example-acl_id";
    deleteAcl(projectId, locationId, clusterId, aclId);
  }

  public static void deleteAcl(
      String projectId, String locationId, String clusterId, String aclId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String name = AclName.of(projectId, locationId, clusterId, aclId).toString();
      client.deleteAcl(name);
      System.out.println("Deleted ACL: " + name);
    }
  }
}
// [END managedkafka_v1_managedkafka_acl_delete]