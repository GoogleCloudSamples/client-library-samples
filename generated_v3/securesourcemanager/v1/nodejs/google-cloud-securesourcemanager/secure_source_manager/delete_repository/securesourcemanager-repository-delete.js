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

// [START securesourcemanager_v1_securesourcemanager_repository_delete]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The caller-chosen ID of the repository to delete (for example, 'example-repository-id').
 * @param {string} projectId - The Google Cloud project ID.
 */
async function deleteRepository(locationId, repositoryId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });
  const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

  try {
    // Initiate the long-running operation to delete the repository
    const [operation] = await client.deleteRepository({name});

    // Wait for the long-running operation to complete
    await operation.promise();

    console.log(`Deleted repository: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while deleting repository: ${name}`);
    } else {
      console.error(`error: Failed to delete repository ${name}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteRepository };
// [END securesourcemanager_v1_securesourcemanager_repository_delete]