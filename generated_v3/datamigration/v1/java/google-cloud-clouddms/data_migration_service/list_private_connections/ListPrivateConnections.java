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

package com.google.cloud.datamigration.v1;

// [START datamigration_v1_datamigrationservice_privateconnections_list]
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.LocationName;
import com.google.cloud.clouddms.v1.PrivateConnection;
import java.io.IOException;
import java.time.Instant;

public class ListPrivateConnections {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listPrivateConnections(projectId, locationId);
  }

  /** Lists Database Migration Service private connections in a project and location. */
  public static void listPrivateConnections(String projectId, String locationId)
      throws IOException {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (PrivateConnection privateConnection :
          client.listPrivateConnections(parent).iterateAll()) {
        System.out.println("Private connection name: " + privateConnection.getName());
        System.out.println("Display name: " + privateConnection.getDisplayName());
        if (privateConnection.hasCreateTime()) {
          System.out.println(
              "Create time: "
                  + Instant.ofEpochSecond(
                      privateConnection.getCreateTime().getSeconds(),
                      privateConnection.getCreateTime().getNanos()));
        }
        if (privateConnection.hasVpcPeeringConfig()) {
          System.out.println("Subnet: " + privateConnection.getVpcPeeringConfig().getSubnet());
          System.out.println("VPC: " + privateConnection.getVpcPeeringConfig().getVpcName());
        }
      }
    }
  }
}
// [END datamigration_v1_datamigrationservice_privateconnections_list]