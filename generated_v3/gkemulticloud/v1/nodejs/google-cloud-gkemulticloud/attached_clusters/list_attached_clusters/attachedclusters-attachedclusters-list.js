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

// [START gkemulticloud_v1_attachedclusters_attachedclusters_list]
'use strict';

const {AttachedClustersClient} = require('@google-cloud/gkemulticloud');
const {status} = require('@grpc/grpc-js');

/**
 * Lists attached clusters in a Google Cloud project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region or location where the attached clusters reside (for example, 'us-west1').
 */
async function listAttachedClusters(projectId, locationId) {
  const client = new AttachedClustersClient({
    apiEndpoint: `${locationId}-gkemulticloud.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [clusters] = await client.listAttachedClusters(request);

    console.log(`Retrieved ${clusters.length} attached cluster(s).`);
    for (const cluster of clusters) {
      console.log(`Cluster name: ${cluster.name}`);
      console.log(`Platform version: ${cluster.platformVersion}`);
      console.log(`State: ${cluster.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    } else {
      console.error(`error: listAttachedClusters failed (projectId=${projectId}, locationId=${locationId}): ${err.message}`);
    }
    throw err;
  } finally {
    await client.close();
  }
}

module.exports = { listAttachedClusters };
// [END gkemulticloud_v1_attachedclusters_attachedclusters_list]