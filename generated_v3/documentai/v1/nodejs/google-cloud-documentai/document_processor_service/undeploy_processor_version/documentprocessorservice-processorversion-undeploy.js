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

// [START documentai_v1_documentprocessorservice_undeploy_processor_version]

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai');
const {status} = require('@grpc/grpc-js');

/**
 * Undeploys the specified processor version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the processor resides, such as 'us' or 'eu'.
 * @param {string} processorId - The server-generated ID of the processor.
 * @param {string} processorVersionId - The server-generated ID of the processor version to undeploy.
 */
async function undeployProcessorVersion(
  projectId,
  locationId,
  processorId,
  processorVersionId
) {
  const name = `projects/${projectId}/locations/${locationId}/processors/${processorId}/processorVersions/${processorVersionId}`;

  try {
    const client = new DocumentProcessorServiceClient({
      apiEndpoint: `${locationId}-documentai.googleapis.com`,
    });

    // UndeployProcessorVersion initiates a long-running operation.
    const [operation] = await client.undeployProcessorVersion({name});
    await operation.promise();

    console.log(`Processor version undeployed: ${name}`);
  } catch (err) {
    if (
      err.code === status.INVALID_ARGUMENT &&
      (err.message.includes('pretrained') ||
        err.message.includes('cannot change states'))
    ) {
      console.log(
        `Processor version is pretrained and cannot be undeployed: ${name}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Check that the resource is currently deployed and is not set as default: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the processor version is custom-trained and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UndeployProcessorVersion request failed for processor version ${processorVersionId} in processor ${processorId}, project ${projectId}, location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END documentai_v1_documentprocessorservice_undeploy_processor_version]

module.exports = {undeployProcessorVersion};