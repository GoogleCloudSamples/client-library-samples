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

// [START composer_v1beta1_environments_poll_airflow_command]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');
const {status} = require('@grpc/grpc-js');

const client = new v1beta1.EnvironmentsClient();

/**
 * Polls an Airflow CLI command execution in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Cloud Composer environment.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The identifier of the Cloud Composer environment.
 * @param {string} executionId - The unique ID of the Airflow CLI command execution.
 * @param {string} pod - The name of the pod where the Airflow CLI command is executed.
 * @param {string} podNamespace - The Kubernetes namespace of the pod where the Airflow CLI command is executed.
 * @param {string} nextLineNumber - Line number from which new logs should be fetched.
 */
async function pollAirflowCommand(projectId, locationId, environmentId, executionId, pod, podNamespace, nextLineNumber) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;

    const request = {
      environment,
      executionId,
      pod,
      podNamespace,
      nextLineNumber: Number(nextLineNumber),
    };

    const [response] = await client.pollAirflowCommand(request);

    console.log(`Airflow command execution finished: ${response.outputEnd}`);

    if (response.output) {
      for (const line of response.output) {
        console.log(`Line ${line.lineNumber}: ${line.content}`);
      }
    }

    if (response.exitInfo) {
      console.log(`Exit code: ${response.exitInfo.exitCode}`);
      if (response.exitInfo.error) {
        console.log(`Exit error: ${response.exitInfo.error}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Airflow execution or environment not found for project=${projectId}, location=${locationId}, environment=${environmentId}, execution=${executionId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId}, location=${locationId}, environment=${environmentId}, execution=${executionId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId}, location=${locationId}, environment=${environmentId}, execution=${executionId}: ${err.message}`);
    } else {
      console.error(`error: failed to poll Airflow command for project=${projectId}, location=${locationId}, environment=${environmentId}, execution=${executionId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { pollAirflowCommand };
// [END composer_v1beta1_environments_poll_airflow_command]