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

// [START managedkafka_v1_managedkafka_acl_create]
import com.google.cloud.managedkafka.v1.Acl;
import com.google.cloud.managedkafka.v1.AclEntry;
import com.google.cloud.managedkafka.v1.CreateAclRequest;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import java.io.IOException;

public class CreateAcl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String aclId = "example-acl-id";
    createAcl(projectId, locationId, clusterId, aclId);
  }

  public static void createAcl(String projectId, String locationId, String clusterId, String aclId)
      throws IOException {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      Acl acl =
          Acl.newBuilder()
              .addAclEntries(
                  AclEntry.newBuilder()
                      .setPrincipal("User:*")
                      .setPermissionType("ALLOW")
                      .setOperation("READ")
                      .setHost("*")
                      .build())
              .build();

      CreateAclRequest request =
          CreateAclRequest.newBuilder()
              .setParent(parent)
              .setAclId(aclId)
              .setAcl(acl)
              .build();

      Acl response = client.createAcl(request);
      System.out.println("Created ACL: " + response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafka_acl_create]