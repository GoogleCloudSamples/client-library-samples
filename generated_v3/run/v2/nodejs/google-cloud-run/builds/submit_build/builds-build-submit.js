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

// [START run_v2_builds_submit_build]

const {BuildsClient} = require('@google-cloud/run');
const {status} = require('@grpc/grpc-js');

const client = new BuildsClient();

/**
 * Use the submitBuild method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the build will execute.
 * @param {string} bucketId - The Google Cloud Storage bucket containing the source code archive.
 * @param {string} objectId - The Google Cloud Storage object containing the source code archive.
 * @param {string} imageUri - The Artifact Registry URI where the built container image will be stored.
 */
async function submitBuild(projectId, locationId, bucketId, objectId, imageUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const storageSource = {
      bucket: bucketId,
      object: objectId,
    };
    const dockerBuild = {};

    const request = {
      parent,
      storageSource,
      imageUri,
      dockerBuild,
    };

    const [response] = await client.submitBuild(request);
    console.log(`Build submitted for image: ${imageUri}`);
    if (response.buildOperation) {
      console.log(`Build operation name: ${response.buildOperation.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the source bucket, object, or location exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: SubmitBuild request failed for image ${imageUri} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END run_v2_builds_submit_build]

module.exports = { submitBuild };