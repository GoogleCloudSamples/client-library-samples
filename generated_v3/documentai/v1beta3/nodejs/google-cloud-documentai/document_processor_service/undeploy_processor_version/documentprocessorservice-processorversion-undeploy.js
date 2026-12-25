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

// [START documentai_v1beta3_documentprocessorservice_undeploy_processor_version]
'use strict';

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai').v1beta3;

/**
 * Undeploys a Document AI processor version.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or multi-region hosting the processor (for example, 'us' or 'eu').
 * @param {string} processorId - The server-generated ID of the processor.
 * @param {string} processorVersionId - The server-generated ID of the processor version to undeploy.
 */
async function undeployProcessorVersion(projectId, locationId, processorId, processorVersionId) {
  const client = new DocumentProcessorServiceClient({
    apiEndpoint: `${locationId}-documentai.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/processors/${processorId}/processorVersions/${processorVersionId}`;

    const [operation] = await client.undeployProcessorVersion({name});
    console.log(`Undeployment operation started: ${operation.name}`);

    // Wait for the long-running operation to complete
    await operation.promise();
    console.log(`Processor version undeployed successfully: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to undeploy processor version ${processorVersionId} in processor ${processorId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {undeployProcessorVersion};
// [END documentai_v1beta3_documentprocessorservice_undeploy_processor_version]