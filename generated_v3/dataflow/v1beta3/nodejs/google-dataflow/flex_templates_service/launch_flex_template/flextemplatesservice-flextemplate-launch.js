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

// [START dataflow_v1beta3_flextemplatesservice_launch_flex_template]
'use strict';

const {FlexTemplatesServiceClient} = require('@google-cloud/dataflow');
const {status} = require('@grpc/grpc-js');

const client = new FlexTemplatesServiceClient();

/**
 * Launches a Dataflow Flex Template job.
 *
 * @param {string} projectId - The ID of the Google Cloud project that the job belongs to.
 * @param {string} locationId - The regional endpoint for the Dataflow job (for example, us-central1).
 * @param {string} topicId - The Pub/Sub topic ID where generated messages are published.
 */
async function launchFlexTemplate(projectId, locationId, topicId) {
  try {
    const launchParameter = {
      jobName: `example-flex-job-${Date.now()}`,
      containerSpecGcsPath:
        'gs://dataflow-templates/latest/flex/Streaming_Data_Generator',
      parameters: {
        schemaTemplate: 'GAME_EVENT',
        qps: '1',
        topic: `projects/${projectId}/topics/${topicId}`,
      },
    };

    const request = {
      projectId,
      location: locationId,
      launchParameter,
    };

    const [response] = await client.launchFlexTemplate(request);
    const job = response.job;
    console.log(`Job ID: ${job?.id}`);
    console.log(`Job Name: ${job?.name}`);
    console.log(`Create Time: ${job?.createTime?.seconds}`);
    console.log(`Current State: ${job?.currentState}`);
    console.log(`Project ID: ${job?.projectId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: resource not found (projectId=${projectId}, location=${locationId}, topicId=${topicId}): ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: job already exists (projectId=${projectId}, location=${locationId}, topicId=${topicId}): ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument provided (projectId=${projectId}, location=${locationId}, topicId=${topicId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied (projectId=${projectId}, location=${locationId}, topicId=${topicId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to launch flex template (projectId=${projectId}, location=${locationId}, topicId=${topicId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { launchFlexTemplate };
// [END dataflow_v1beta3_flextemplatesservice_launch_flex_template]