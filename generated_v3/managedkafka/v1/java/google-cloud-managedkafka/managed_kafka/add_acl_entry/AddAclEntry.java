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

// [START managedkafka_v1_managedkafka_add_acl_entry]
import com.google.cloud.managedkafka.v1.AclEntry;
import com.google.cloud.managedkafka.v1.AddAclEntryResponse;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;

public class AddAclEntry {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String aclId = "example-acl-id";
    addAclEntry(projectId, locationId, clusterId, aclId);
  }

  public static void addAclEntry(
      String projectId, String locationId, String clusterId, String aclId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String acl =
          String.format(
              "projects/%s/locations/%s/clusters/%s/acls/%s",
              projectId, locationId, clusterId, aclId);

      // Managed Service for Apache Kafka requires the host parameter to be '*'.
      AclEntry aclEntry =
          AclEntry.newBuilder()
              .setPrincipal("User:*")
              .setPermissionType("ALLOW")
              .setOperation("READ")
              .setHost("*")
              .build();

      AddAclEntryResponse response = client.addAclEntry(acl, aclEntry);
      System.out.println("Added ACL entry: " + acl);
    }
  }
}
// [END managedkafka_v1_managedkafka_add_acl_entry]