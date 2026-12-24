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

// [START composer_v1beta1_environments_stop_airflow_command]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.EnvironmentsClient();

/**
 * Stops an Airflow CLI command execution in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud Composer environment.
 * @param {string} locationId - The Compute Engine region of the Cloud Composer environment (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment.
 * @param {string} executionId - The unique ID of the Airflow command execution to stop, obtained from a prior ExecuteAirflowCommand response.
 * @param {string} pod - The name of the Kubernetes pod where the Airflow command is executing.
 * @param {string} podNamespace - The namespace of the pod where the Airflow command is executing (for example, 'composer-user-workloads').
 * @param {boolean} force - Whether to forcefully terminate execution (SIGKILL) if true, or stop gracefully for cleanup if false.
 */
async function stopAirflowCommand(projectId, locationId, environmentId, executionId, pod, podNamespace, force) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const request = {
      environment,
      executionId,
      pod,
      podNamespace,
      force: force === true || force === 'true',
    };

    const [response] = await client.stopAirflowCommand(request);
    console.log(`Command execution stopped: ${response.isDone}`);
    if (response.output && response.output.length > 0) {
      console.log('Output:');
      response.output.forEach(line => console.log(line));
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Airflow command execution ${executionId} or environment ${environmentId} not found (project=${projectId}, location=${locationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid arguments for stopAirflowCommand (project=${projectId}, location=${locationId}, environment=${environmentId}, execution=${executionId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: environment ${environmentId} is not in a valid state to stop command ${executionId} (project=${projectId}, location=${locationId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API error (${err.code}) stopping command ${executionId} in ${environmentId} (project=${projectId}, location=${locationId}): ${err.message}`);
    } else {
      console.error(`error: unexpected failure stopping command ${executionId} in ${environmentId} (project=${projectId}, location=${locationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {stopAirflowCommand};
// [END composer_v1beta1_environments_stop_airflow_command]
