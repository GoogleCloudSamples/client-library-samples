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

// [START file_v1beta1_cloudfilestoremanager_promote_replica]
'use strict';

const {CloudFilestoreManagerClient} = require('@google-cloud/filestore');

const client = new CloudFilestoreManagerClient();

/**
 * Promotes a standby Filestore replica instance to a standalone active instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (region or zone) where the Filestore instance is located (for example, 'us-central1' or 'us-central1-c').
 * @param {string} instanceId - The resource ID of the existing Filestore standby instance (replica) to promote (for example, 'example-replica-instance').
 */
async function promoteReplica(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

    const request = {
      name,
    };

    // PromoteReplica initiates a long-running operation.
    const [operation] = await client.promoteReplica(request);
    const [instance] = await operation.promise();

    console.log(`Promoted replica instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
    console.log(`Tier: ${instance.tier}`);
  } catch (err) {
    console.error(
      `error: promoteReplica failed (projectId=${projectId}, locationId=${locationId}, instanceId=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { promoteReplica };
// [END file_v1beta1_cloudfilestoremanager_promote_replica]