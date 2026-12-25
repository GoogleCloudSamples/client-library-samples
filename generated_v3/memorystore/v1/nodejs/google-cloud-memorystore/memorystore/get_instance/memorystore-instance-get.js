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

// [START memorystore_v1_memorystore_instance_get]
'use strict';

const {MemorystoreClient} = require('@google-cloud/memorystore');

const client = new MemorystoreClient({fallback: true});

/**
 * Gets details of a Memorystore instance.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the instance is located (for example, 'us-central1').
 * @param {string} instanceId - The ID of the Memorystore instance to retrieve. Must be 4-63 characters, start with a letter or digit, contain lowercase letters, digits, and hyphens, and not end with a hyphen (for example, 'example-instance').
 */
async function getInstance(projectId, locationId, instanceId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/instances/${instanceId}`;
    const request = {
      name,
    };

    const [instance] = await client.getInstance(request);

    console.log(`Retrieved instance: ${instance.name}`);
    console.log(`State: ${instance.state}`);
    console.log(`Node type: ${instance.nodeType}`);
  } catch (err) {
    console.error(
      `error: getInstance failed for project=${projectId}, location=${locationId}, instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getInstance };
// [END memorystore_v1_memorystore_instance_get]