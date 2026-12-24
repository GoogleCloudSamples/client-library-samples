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

// [START securesourcemanager_v1_securesourcemanager_repository_create]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Creates a Secure Source Manager repository.
 *
 * @param {string} locationId - The Google Cloud region where the instance and repository are located (for example, 'us-central1').
 * @param {string} repositoryId - The ID to use for the repository (4 to 63 characters, lowercase letters, digits, and hyphens).
 * @param {string} instanceId - The ID of the Secure Source Manager instance in which to host the repository.
 * @param {string} projectId - The Google Cloud project ID.
 */
async function createRepository(locationId, repositoryId, instanceId, projectId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const repository = {
      instance: `projects/${projectId}/locations/${locationId}/instances/${instanceId}`,
    };
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      repositoryId,
      repository,
    };

    const [operation] = await client.createRepository(request);
    const [response] = await operation.promise();

    console.log(`Repository ID: ${response.name}`);
    if (response.createTime) {
      console.log(`Create Time: ${response.createTime.seconds}`);
    }
    console.log(`Instance: ${response.instance}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: repository ${repositoryId} already exists in project=${projectId} location=${locationId} instance=${instanceId}: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied creating repository=${repositoryId} in project=${projectId} location=${locationId} instance=${instanceId}: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: instance=${instanceId} or location=${locationId} not found in project=${projectId} for repository=${repositoryId}: ${err.message}`
      );
    } else {
      console.error(
        `error: failed creating repository=${repositoryId} in project=${projectId} location=${locationId} instance=${instanceId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { createRepository };
// [END securesourcemanager_v1_securesourcemanager_repository_create]