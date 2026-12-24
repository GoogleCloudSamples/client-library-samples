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

// [START composer_v1_environments_poll_airflow_command]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');

const client = new EnvironmentsClient();

/**
 * Polls the execution status and log output of an Airflow CLI command in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region hosting the Cloud Composer environment (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment.
 * @param {string} executionId - The unique execution ID of the Airflow command from ExecuteAirflowCommandResponse.
 * @param {string} pod - The name of the pod where the Airflow command runs.
 * @param {string} podNamespace - The namespace of the pod where the Airflow command runs.
 */
async function pollAirflowCommand(projectId, locationId, environmentId, executionId, pod, podNamespace) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const nextLineNumber = 1;

    const request = {
      environment,
      executionId,
      pod,
      podNamespace,
      nextLineNumber,
    };

    const [response] = await client.pollAirflowCommand(request);

    console.log(`Polled execution: ${executionId}`);
    if (response.exitInfo) {
      console.log(`Exit code: ${response.exitInfo.exitCode}`);
      if (response.exitInfo.error) {
        console.error(`error: command exit error: ${response.exitInfo.error}`);
      }
    }
    if (response.output) {
      for (const line of response.output) {
        console.log(`Line ${line.lineNumber}: ${line.content}`);
      }
    }
    console.log(`Output ended: ${response.outputEnd}`);
  } catch (err) {
    console.error(
      `error: pollAirflowCommand failed for project=${projectId} location=${locationId} environment=${environmentId} execution=${executionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { pollAirflowCommand };
// [END composer_v1_environments_poll_airflow_command]