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

// [START managedkafka_v1_managedkafka_acls_list]
import com.google.cloud.managedkafka.v1.Acl;
import com.google.cloud.managedkafka.v1.ClusterName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import java.io.IOException;

public class ListAcls {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    listAcls(projectId, locationId, clusterId);
  }

  /**
   * Lists the ACLs in a Managed Service for Apache Kafka cluster.
   */
  public static void listAcls(String projectId, String locationId, String clusterId)
      throws IOException {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      for (Acl acl : client.listAcls(parent).iterateAll()) {
        System.out.println("ACL Name: " + acl.getName());
        System.out.println("Pattern Type: " + acl.getPatternType());
        System.out.println("Resource Name: " + acl.getResourceName());
        System.out.println("Resource Type: " + acl.getResourceType());
      }
    }
  }
}
// [END managedkafka_v1_managedkafka_acls_list]