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

// [START documentai_v1beta3_documentprocessorservice_evaluation_get]

const {DocumentProcessorServiceClient} = require('@google-cloud/documentai');
const {status} = require('@grpc/grpc-js');

const client = new DocumentProcessorServiceClient();

/**
 * Use the getEvaluation method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the processor resides.
 * @param {string} processorId - The server-generated ID of the processor.
 * @param {string} processorVersionId - The server-generated ID of the processor version.
 * @param {string} evaluationId - The server-generated ID of the evaluation to retrieve.
 */
async function getEvaluation(projectId, locationId, processorId, processorVersionId, evaluationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/processors/${processorId}/processorVersions/${processorVersionId}/evaluations/${evaluationId}`;

    const request = {
      name,
    };

    const [evaluation] = await client.getEvaluation(request);

    console.log(`Retrieved evaluation: ${evaluation.name}`);
    if (evaluation.documentCounters) {
      console.log(
        `Evaluated documents count: ${evaluation.documentCounters.evaluatedDocumentsCount || 0}`
      );
    }
    return evaluation;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetEvaluation request failed for evaluation ${evaluationId} on processor version ${processorVersionId} of processor ${processorId} in project ${projectId} at location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END documentai_v1beta3_documentprocessorservice_evaluation_get]

module.exports = { getEvaluation };