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

// [START file_v1_cloudfilestoremanager_promote_replica]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');
const {status} = require('@grpc/grpc-js');

const client = new CloudFilestoreManagerClient();

/**
 * Promotes a Filestore standby instance (replica) to a standalone instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location of the standby instance (for example, 'us-central1-c').
 * @param {string} instanceId - The resource ID of the Filestore standby instance to promote (for example, 'example-replica-instance').
 */
async function promoteReplica(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      name,
    };

    // PromoteReplica initiates a long-running operation
    const [operation] = await client.promoteReplica(request);
    const [response] = await operation.promise();

    console.log(`Promoted replica instance: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Filestore instance not found (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Filestore instance is not in a valid state to be promoted (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Failed to promote replica (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { promoteReplica };
// [END file_v1_cloudfilestoremanager_promote_replica]