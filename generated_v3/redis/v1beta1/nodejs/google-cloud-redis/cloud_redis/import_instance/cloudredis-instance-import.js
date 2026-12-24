/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START redis_v1beta1_cloudredis_import_instance]
'use strict';

const {CloudRedisClient} = require('@google-cloud/redis');

const client = new CloudRedisClient();

/**
 * Imports a Redis RDB snapshot file from Cloud Storage into an existing Redis instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} instanceId - ID of the Instance (for example, 'example-instance-id')
 * @param {string} gcsUri - The Cloud Storage URI of the RDB snapshot file (for example, 'gs://example-bucket/dump.rdb')
 */
async function importInstance(projectId, locationId, instanceId, gcsUri) {
  try {
    const inputConfig = {
      gcsSource: {
        uri: gcsUri,
      },
    };
    const name = client.instancePath(projectId, locationId, instanceId);

    const [operation] = await client.importInstance({
      name,
      inputConfig,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Instance ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName || 'N/A'}`);
    console.log(
      `Create Time: ${response.createTime ? new Date(Number(response.createTime.seconds) * 1000).toISOString() : 'N/A'}`
    );
    console.log(`Host: ${response.host}`);
    console.log(`Memory Size (GB): ${response.memorySizeGb}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: Failed to import Redis instance (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}, gcsUri=${gcsUri}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { importInstance };
// [END redis_v1beta1_cloudredis_import_instance]