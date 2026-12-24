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

// [START workloadmanager_v1_workloadmanager_executions_list]

const {WorkloadManagerClient} = require('@google-cloud/workloadmanager');
const {status} = require('@grpc/grpc-js');

const client = new WorkloadManagerClient();

/**
 * Lists executions for a specified evaluation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the Evaluation is located.
 * @param {string} evaluationId - The caller-specified identifier of the Evaluation to list executions for.
 */
async function listExecutions(projectId, locationId, evaluationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/evaluations/${evaluationId}`;
    const [executions] = await client.listExecutions({parent});

    console.log(`Listed executions for evaluation ${evaluationId}:`);
    if (executions.length === 0) {
      console.log('No executions found.');
    } else {
      for (const execution of executions) {
        console.log(`Execution: ${execution.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListExecutions request failed for evaluation ${evaluationId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END workloadmanager_v1_workloadmanager_executions_list]

module.exports = { listExecutions };