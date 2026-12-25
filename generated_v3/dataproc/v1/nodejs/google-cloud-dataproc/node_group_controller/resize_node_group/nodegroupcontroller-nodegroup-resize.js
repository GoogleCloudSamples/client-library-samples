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

// [START dataproc_v1_nodegroupcontroller_resize_node_group]
'use strict';

const {NodeGroupControllerClient} = require('@google-cloud/dataproc');

/**
 * Resizes a Dataproc node group to a target number of instances.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} regionId - The Google Cloud region where the cluster is located (for example, 'us-central1')
 * @param {string} clusterId - ID of the Dataproc cluster (for example, 'example-cluster-id')
 * @param {string} nodeGroupId - ID of the node group to resize (for example, 'example-nodegroup-id')
 */
async function resizeNodeGroup(projectId, regionId, clusterId, nodeGroupId) {
  const client = new NodeGroupControllerClient({
    apiEndpoint: `${regionId}-dataproc.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/regions/${regionId}/clusters/${clusterId}/nodeGroups/${nodeGroupId}`;
    const size = 3;

    const request = {
      name,
      size,
    };

    // ResizeNodeGroup initiates a long-running operation.
    const [operation] = await client.resizeNodeGroup(request);
    const [response] = await operation.promise();

    console.log(`Node group resized: ${response.name}`);
    console.log(`Instance count: ${response.nodeGroupConfig?.numInstances}`);
    console.log(`Roles: ${(response.roles || []).join(', ')}`);
  } catch (err) {
    console.error(
      `error: resizeNodeGroup failed (project_id=${projectId}, region_id=${regionId}, cluster_id=${clusterId}, node_group_id=${nodeGroupId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { resizeNodeGroup };
// [END dataproc_v1_nodegroupcontroller_resize_node_group]