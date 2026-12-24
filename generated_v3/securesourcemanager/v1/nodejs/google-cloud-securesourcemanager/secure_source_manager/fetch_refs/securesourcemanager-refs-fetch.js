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

// [START securesourcemanager_v1_securesourcemanager_fetch_refs]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Fetches git references from a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the repository (for example, 'example-repo'). Sourced from an existing repository.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function fetchRefs(locationId, repositoryId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const repository = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const request = {
      repository,
    };

    const [refs] = await client.fetchRefs(request);

    console.log(`Fetched references for repository: ${repository}`);
    for (const ref of refs) {
      console.log(ref);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Repository not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { fetchRefs };
// [END securesourcemanager_v1_securesourcemanager_fetch_refs]