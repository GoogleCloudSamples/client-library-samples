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

// [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]

const {AutoscalingPolicyServiceClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Lists autoscaling policies in a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the autoscaling policies (for example, 'us-central1').
 */
async function listAutoscalingPolicies(projectId, locationId) {
  try {
    const client = new AutoscalingPolicyServiceClient({
      apiEndpoint: `${locationId}-dataproc.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}`;
    const [policies] = await client.listAutoscalingPolicies({parent});

    for (const policy of policies) {
      console.log(`Autoscaling policy ID: ${policy.id}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListAutoscalingPolicies request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]

module.exports = { listAutoscalingPolicies };