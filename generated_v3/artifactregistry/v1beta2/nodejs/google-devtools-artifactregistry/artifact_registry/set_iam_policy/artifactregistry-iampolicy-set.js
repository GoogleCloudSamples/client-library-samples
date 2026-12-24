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

// [START artifactregistry_v1beta2_artifactregistry_set_iam_policy]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Sets the IAM policy for an Artifact Registry repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The regional or multi-regional location of the repository.
 * @param {string} repositoryId - The ID of the repository.
 */
async function setIamPolicy(projectId, locationId, repositoryId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

    // Retrieve the existing policy to obtain the current etag
    const [existingPolicy] = await client.getIamPolicy({resource});

    const policy = {
      bindings: [
        ...(existingPolicy.bindings || []),
        {
          role: 'roles/artifactregistry.reader',
          members: [
            `serviceAccount:example-service-account@${projectId}.iam.gserviceaccount.com`,
          ],
        },
      ],
      etag: existingPolicy.etag,
    };

    const updateMask = {
      paths: ['bindings'],
    };

    const request = {
      resource,
      policy,
      updateMask,
    };

    const [updatedPolicy] = await client.setIamPolicy(request);
    console.log(`Updated IAM policy for resource: ${resource}`);
    console.log(`Policy bindings: ${JSON.stringify(updatedPolicy.bindings, null, 2)}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: repository not found for project=${projectId}, location=${locationId}, repository=${repositoryId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}, repository=${repositoryId}: ${err.message}`);
    } else {
      console.error(`error: failed to set IAM policy for project=${projectId}, location=${locationId}, repository=${repositoryId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { setIamPolicy };
// [END artifactregistry_v1beta2_artifactregistry_set_iam_policy]