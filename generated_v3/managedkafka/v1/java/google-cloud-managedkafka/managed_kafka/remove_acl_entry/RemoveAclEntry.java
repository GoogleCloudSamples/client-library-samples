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

// [START managedkafka_v1_managedkafka_remove_acl_entry]
import com.google.cloud.managedkafka.v1.AclEntry;
import com.google.cloud.managedkafka.v1.AclName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.cloud.managedkafka.v1.RemoveAclEntryRequest;
import com.google.cloud.managedkafka.v1.RemoveAclEntryResponse;

public class RemoveAclEntry {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String aclId = "example-acl-id";
    removeAclEntry(projectId, locationId, clusterId, aclId);
  }

  /**
   * Removes an ACL entry from a Managed Service for Apache Kafka ACL.
   */
  public static void removeAclEntry(
      String projectId, String locationId, String clusterId, String aclId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String acl = AclName.of(projectId, locationId, clusterId, aclId).toString();
      AclEntry aclEntry =
          AclEntry.newBuilder()
              .setPrincipal("User:*")
              .setPermissionType("ALLOW")
              .setOperation("WRITE")
              .setHost("*")
              .build();

      RemoveAclEntryRequest request =
          RemoveAclEntryRequest.newBuilder()
              .setAcl(acl)
              .setAclEntry(aclEntry)
              .build();

      RemoveAclEntryResponse response = client.removeAclEntry(request);
      System.out.println("Removed ACL entry from: " + acl);
      if (response.hasAclDeleted()) {
        System.out.println("ACL deleted: " + response.getAclDeleted());
      } else if (response.hasAcl()) {
        System.out.println("Updated ACL: " + response.getAcl().getName());
      }
    }
  }
}
// [END managedkafka_v1_managedkafka_remove_acl_entry]