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

// [START dataproc_v1_jobcontroller_submit_job_as_operation]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Submits a Spark SQL job to a Dataproc cluster as a long-running operation and waits for completion.
 *
 * @param {string} projectId - Google Cloud project ID that owns the cluster and job.
 * @param {string} region - Dataproc region where the cluster resides.
 * @param {string} clusterName - Name of the Dataproc cluster where the job runs.
 */
async function submitJobAsOperation(projectId, region, clusterName) {
  const client = new JobControllerClient(
    region && region !== 'global'
      ? {apiEndpoint: `${region}-dataproc.googleapis.com`}
      : {}
  );

  try {
    const job = {
      placement: {
        clusterName,
      },
      sparkSqlJob: {
        queryList: {
          queries: ['SHOW TABLES;'],
        },
      },
    };

    const request = {
      projectId,
      region,
      job,
    };

    // Submit the job as a long-running operation
    const [operation] = await client.submitJobAsOperation(request);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Job ID: ${response.reference?.jobId}`);
    console.log(`Cluster Name: ${response.placement?.clusterName}`);
    console.log(`Job State: ${response.status?.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster or resource not found (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument submitting job (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    } else {
      console.error(`error: failed to submit Dataproc job (project=${projectId}, region=${region}, cluster=${clusterName}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { submitJobAsOperation };
// [END dataproc_v1_jobcontroller_submit_job_as_operation]