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

// [START dataproc_v1_nodegroupcontroller_nodegroup_get]
'use strict';

const {NodeGroupControllerClient} = require('@google-cloud/dataproc');

/**
 * Retrieves a Dataproc node group.
 *
 * @param {string} projectId - The Google Cloud project ID that the Dataproc cluster belongs to.
 * @param {string} regionId - The Dataproc region where the cluster and node group reside (for example, 'us-central1').
 * @param {string} clusterId - The name or ID of the Dataproc cluster that contains the node group.
 * @param {string} nodeGroupId - The ID of the node group to retrieve.
 */
async function getNodeGroup(projectId, regionId, clusterId, nodeGroupId) {
  const client = new NodeGroupControllerClient({
    apiEndpoint: `${regionId}-dataproc.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/regions/${regionId}/clusters/${clusterId}/nodeGroups/${nodeGroupId}`;

    const request = {
      name,
    };

    const [response] = await client.getNodeGroup(request);
    console.log(`Retrieved node group: ${response.name}`);
    if (response.nodeGroupConfig) {
      console.log(`Node count: ${response.nodeGroupConfig.numInstances}`);
    }
  } catch (err) {
    console.error(
      `error: getNodeGroup failed for project=${projectId} region=${regionId} cluster=${clusterId} nodeGroup=${nodeGroupId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getNodeGroup };
// [END dataproc_v1_nodegroupcontroller_nodegroup_get]