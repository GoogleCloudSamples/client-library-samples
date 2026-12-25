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

package com.google.cloud.redis.v1beta1;

// [START redis_v1beta1_cloudredis_export_instance]
import com.google.cloud.redis.v1beta1.CloudRedisClient;
import com.google.cloud.redis.v1beta1.GcsDestination;
import com.google.cloud.redis.v1beta1.Instance;
import com.google.cloud.redis.v1beta1.InstanceName;
import com.google.cloud.redis.v1beta1.OutputConfig;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    String bucketName = "example-bucket";
    exportInstance(projectId, locationId, instanceId, bucketName);
  }

  /** Exports a Cloud Memorystore for Redis instance to a Cloud Storage bucket. */
  public static void exportInstance(
      String projectId, String locationId, String instanceId, String bucketName)
      throws Exception {
    try (CloudRedisClient client = CloudRedisClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(
                  GcsDestination.newBuilder()
                      .setUri("gs://" + bucketName + "/redis-backup.rdb")
                      .build())
              .build();

      // ExportInstance is a long-running operation; wait for completion.
      Instance instance = client.exportInstanceAsync(name, outputConfig).get();
      System.out.println("Instance exported successfully: " + instance.getName());
    }
  }
}
// [END redis_v1beta1_cloudredis_export_instance]