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

// [START redis_v1_cloudredis_export_instance]
'use strict';

const {CloudRedisClient} = require('@google-cloud/redis');
const {status} = require('@grpc/grpc-js');

const client = new CloudRedisClient();

/**
 * Exports Redis instance data to a Google Cloud Storage bucket.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Redis instance is located (for example, 'us-central1').
 * @param {string} instanceId - The identifier of the existing Redis instance to export from (for example, 'example-redis-instance').
 * @param {string} bucketName - The Cloud Storage bucket name for the exported RDB file (for example, 'example-bucket').
 */
async function exportInstance(projectId, locationId, instanceId, bucketName) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const outputConfig = {
      gcsDestination: {
        uri: `gs://${bucketName}/redis-backup.rdb`,
      },
    };

    const [operation] = await client.exportInstance({
      name,
      outputConfig,
    });

    const [response] = await operation.promise();
    console.log(`Exported instance: ${response.name || name}`);
    if (response.displayName) {
      console.log(`Display Name: ${response.displayName}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
    if (response.tier) {
      console.log(`Tier: ${response.tier}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Instance not found (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied exporting instance (project=${projectId}, location=${locationId}, instance=${instanceId}, bucket=${bucketName}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Precondition failed exporting instance (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to export instance (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { exportInstance };
// [END redis_v1_cloudredis_export_instance]