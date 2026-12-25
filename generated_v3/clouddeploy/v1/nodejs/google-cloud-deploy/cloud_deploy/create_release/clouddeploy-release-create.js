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

'use strict';

// [START clouddeploy_v1_clouddeploy_release_create]

const {CloudDeployClient} = require('@google-cloud/deploy');
const {status} = require('@grpc/grpc-js');

const client = new CloudDeployClient();

/**
 * Creates a release for a delivery pipeline.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} releaseId - The caller-chosen identifier of the Release to create. Must start with a lowercase letter and contain only lowercase letters, numbers, and hyphens (up to 63 characters, for example, 'example-release').
 * @param {string} deliveryPipelineId - The ID of the existing DeliveryPipeline.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 */
async function createRelease(projectId, releaseId, deliveryPipelineId, locationId) {
  try {
    const parent = client.deliveryPipelinePath(
      projectId,
      locationId,
      deliveryPipelineId
    );
    const release = {
      description: 'Sample release',
      skaffoldConfigUri: 'gs://example-bucket/skaffold.tar.gz',
    };

    const [operation] = await client.createRelease({
      parent,
      releaseId,
      release,
    });
    const [response] = await operation.promise();

    console.log(`Release created: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the release ID is unique: ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the delivery pipeline exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateRelease request failed for release ${releaseId} in delivery pipeline ${deliveryPipelineId} (project ${projectId}, location ${locationId}): ${err.message}`
      );
    }
  }
}

// [END clouddeploy_v1_clouddeploy_release_create]

module.exports = { createRelease };