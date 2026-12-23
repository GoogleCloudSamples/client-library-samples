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

// [START dataproc_v1_jobcontroller_submit_job]
'use strict';

const {JobControllerClient} = require('@google-cloud/dataproc');

/**
 * Submits a Spark SQL job to a Dataproc cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} region - The Google Cloud region where the cluster is located (for example, 'us-central1').
 * @param {string} clusterName - The name of the Dataproc cluster where the job is submitted (for example, 'example-cluster').
 */
async function submitJob(projectId, region, clusterName) {
  const client = new JobControllerClient({
    apiEndpoint: `${region}-dataproc.googleapis.com`,
  });

  try {
    const sparkSqlJob = {
      queryList: {
        queries: ['SELECT 1;'],
      },
    };

    const job = {
      placement: {
        clusterName: clusterName,
      },
      sparkSqlJob: sparkSqlJob,
    };

    const request = {
      projectId: projectId,
      region: region,
      job: job,
    };

    const [response] = await client.submitJob(request);
    console.log(`Cluster Name: ${response.placement?.clusterName}`);
    console.log(`Job ID: ${response.reference?.jobId}`);
    console.log(`State: ${response.status?.state}`);
  } catch (err) {
    console.error(
      `error: failed to submit job for project=${projectId} region=${region} cluster=${clusterName}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { submitJob };
// [END dataproc_v1_jobcontroller_submit_job]