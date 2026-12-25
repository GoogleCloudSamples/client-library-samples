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

// [START workloadmanager_v1_workloadmanager_execution_delete]
'use strict';

const {WorkloadManagerClient} = require('@google-cloud/workloadmanager');
const {status} = require('@grpc/grpc-js');

const client = new WorkloadManagerClient();

/**
 * Deletes a Workload Manager execution.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location where the evaluation and execution reside.
 * @param {string} evaluationId - The identifier of the evaluation. Sourced from an existing Evaluation resource.
 * @param {string} executionId - The identifier of the execution to delete. Sourced from an existing Execution resource (for example, from ListExecutions or RunEvaluation).
 */
async function deleteExecution(projectId, locationId, evaluationId, executionId) {
  try {
    const name = client.executionPath(
      projectId,
      locationId,
      evaluationId,
      executionId
    );

    const [operation] = await client.deleteExecution({name});
    await operation.promise();

    console.log(`Execution deleted successfully: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: execution not found (projectId=${projectId}, locationId=${locationId}, evaluationId=${evaluationId}, executionId=${executionId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition check failed (projectId=${projectId}, locationId=${locationId}, evaluationId=${evaluationId}, executionId=${executionId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete execution (projectId=${projectId}, locationId=${locationId}, evaluationId=${evaluationId}, executionId=${executionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteExecution };
// [END workloadmanager_v1_workloadmanager_execution_delete]