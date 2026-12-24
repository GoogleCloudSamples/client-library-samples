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

package com.google.cloud.redis.v1;

// [START redis_v1_cloudredis_import_instance]
import com.google.cloud.redis.v1.CloudRedisClient;
import com.google.cloud.redis.v1.GcsSource;
import com.google.cloud.redis.v1.InputConfig;
import com.google.cloud.redis.v1.Instance;
import com.google.cloud.redis.v1.InstanceName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    String gcsUri = "gs://example-bucket/redis-backup.rdb";
    importInstance(projectId, locationId, instanceId, gcsUri);
  }

  // Imports a Redis RDB snapshot file from Cloud Storage into a Redis instance.
  public static void importInstance(
      String projectId, String locationId, String instanceId, String gcsUri) throws Exception {
    try (CloudRedisClient client = CloudRedisClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();
      InputConfig inputConfig =
          InputConfig.newBuilder()
              .setGcsSource(GcsSource.newBuilder().setUri(gcsUri).build())
              .build();

      // Cloud Redis import operations are long-running; wait for the operation to complete.
      Instance instance = client.importInstanceAsync(name, inputConfig).get(15, TimeUnit.MINUTES);
      System.out.println("Imported Redis instance: " + instance.getName());
    }
  }
}
// [END redis_v1_cloudredis_import_instance]