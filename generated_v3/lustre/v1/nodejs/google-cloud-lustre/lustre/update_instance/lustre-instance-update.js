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

// [START lustre_v1_lustre_instance_update]
'use strict';

const {LustreClient} = require('@google-cloud/lustre');

const client = new LustreClient({fallback: true});

/**
 * Updates a Managed Lustre instance description.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud zone (for example, 'us-central1-a') where the instance is located.
 * @param {string} instanceId - The ID of the Managed Lustre instance (for example, 'example-instance'). Must start with a letter, contain 1-63 lowercase letters, numbers, or hyphens, and end with a letter or number.
 */
async function updateInstance(projectId, locationId, instanceId) {
  try {
    const instance = {
      name: `projects/${projectId}/locations/${locationId}/instances/${instanceId}`,
      description: 'Updated Managed Lustre instance description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateInstance({
      instance,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated instance: ${response.name}`);
    if (response.description) {
      console.log(`Description: ${response.description}`);
    }
    if (response.filesystem) {
      console.log(`Filesystem: ${response.filesystem}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to update Lustre instance (project=${projectId}, location=${locationId}, instance=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateInstance };
// [END lustre_v1_lustre_instance_update]