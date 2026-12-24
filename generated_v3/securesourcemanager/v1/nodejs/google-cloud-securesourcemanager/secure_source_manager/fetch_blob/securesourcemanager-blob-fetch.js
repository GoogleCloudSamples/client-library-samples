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

// [START securesourcemanager_v1_securesourcemanager_fetch_blob]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Fetches a Git blob from a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} repositoryId - The caller-chosen ID of the repository (for example, 'example-repo'). Valid format is 4-63 lowercase alphanumeric characters or hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} sha - The 40-character SHA-1 hash of the Git blob to retrieve.
 */
async function fetchBlob(locationId, repositoryId, projectId, sha) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    // Construct the repository resource name from the provided identifiers.
    const repository = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    const request = {
      repository,
      sha,
    };

    const [response] = await client.fetchBlob(request);
    console.log(`Blob SHA: ${response.sha}`);
    console.log(`Content (base64): ${response.content}`);
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: fetchBlob failed for project=${projectId} location=${locationId} repository=${repositoryId} sha=${sha} (code=${err.code}): ${err.message}`
      );
    } else {
      console.error(
        `error: fetchBlob failed for project=${projectId} location=${locationId} repository=${repositoryId} sha=${sha}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { fetchBlob };
// [END securesourcemanager_v1_securesourcemanager_fetch_blob]