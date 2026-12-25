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

// [START securesourcemanager_v1_securesourcemanager_repository_get]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the repository to retrieve.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function getRepository(locationId, repositoryId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    const [repository] = await client.getRepository({
      name,
    });

    console.log(`Repository retrieved: ${repository.name}`);
    if (repository.createTime) {
      console.log(`Create Time: ${repository.createTime.seconds}`);
    }
    if (repository.instance) {
      console.log(`Instance: ${repository.instance}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository not found (project=${projectId}, location=${locationId}, repository=${repositoryId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, repository=${repositoryId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve repository (project=${projectId}, location=${locationId}, repository=${repositoryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getRepository };
// [END securesourcemanager_v1_securesourcemanager_repository_get]