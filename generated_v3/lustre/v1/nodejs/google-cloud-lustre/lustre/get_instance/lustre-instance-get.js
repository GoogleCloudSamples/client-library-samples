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

// [START lustre_v1_lustre_instance_get]
'use strict';

const {LustreClient} = require('@google-cloud/lustre');

const client = new LustreClient({fallback: true});

/**
 * Retrieves details of a Managed Lustre instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location (zone) where the instance is located (for example, 'us-west1-b').
 * @param {string} instanceId - The identifier of the Managed Lustre instance (for example, 'example-instance').
 */
async function getInstance(projectId, locationId, instanceId) {
  const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;

  try {
    const [instance] = await client.getInstance({name});

    const creationDate =
      instance.createTime && instance.createTime.seconds
        ? new Date(Number(instance.createTime.seconds) * 1000).toISOString()
        : 'N/A';

    console.log(`Resource ID: ${instance.name}`);
    console.log(`Creation Date: ${creationDate}`);
    console.log(`Capacity (GiB): ${instance.capacityGib}`);
    console.log(`Filesystem: ${instance.filesystem}`);
    console.log(`State: ${instance.state}`);
  } catch (err) {
    console.error(
      `error: Failed to get Managed Lustre instance (project_id=${projectId}, location_id=${locationId}, instance_id=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getInstance };
// [END lustre_v1_lustre_instance_get]