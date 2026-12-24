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

// [START managedkafka_v1_managedkafka_acl_update]
import com.google.cloud.managedkafka.v1.Acl;
import com.google.cloud.managedkafka.v1.AclEntry;
import com.google.cloud.managedkafka.v1.AclName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAcl {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String aclId = "example-acl_id";
    updateAcl(projectId, locationId, clusterId, aclId);
  }

  public static void updateAcl(String projectId, String locationId, String clusterId, String aclId)
      throws IOException {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String aclName = AclName.of(projectId, locationId, clusterId, aclId).toString();

      // Retrieve the current ACL to get the etag required for optimistic concurrency control
      Acl existingAcl = client.getAcl(aclName);

      Acl acl =
          Acl.newBuilder()
              .setName(aclName)
              .setEtag(existingAcl.getEtag())
              .addAclEntries(
                  AclEntry.newBuilder()
                      .setPrincipal("User:*")
                      .setPermissionType("ALLOW")
                      .setOperation("READ")
                      .setHost("*")
                      .build())
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("acl_entries").build();

      Acl response = client.updateAcl(acl, updateMask);
      System.out.println("Updated ACL: " + response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafka_acl_update]