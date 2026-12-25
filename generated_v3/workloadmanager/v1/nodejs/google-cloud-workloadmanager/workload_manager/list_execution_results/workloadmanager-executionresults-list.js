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

// [START workloadmanager_v1_workloadmanager_executionresults_list]

const {WorkloadManagerClient} = require('@google-cloud/workloadmanager');
const {status} = require('@grpc/grpc-js');

const client = new WorkloadManagerClient();

/**
 * Use the listExecutionResults method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID where the evaluation is configured.
 * @param {string} evaluationId - The caller-specified identifier or existing ID of the evaluation.
 * @param {string} executionId - The caller-specified identifier or existing ID of the execution run.
 */
async function listExecutionResults(projectId, locationId, evaluationId, executionId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/evaluations/${evaluationId}/executions/${executionId}`;

    const request = {
      parent,
    };

    const [executionResults] = await client.listExecutionResults(request);

    if (!executionResults || executionResults.length === 0) {
      console.log('No execution results found.');
      return;
    }

    for (const result of executionResults) {
      console.log(`Execution result rule: ${result.rule}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListExecutionResults request failed for execution ${executionId} in evaluation ${evaluationId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END workloadmanager_v1_workloadmanager_executionresults_list]

module.exports = { listExecutionResults };