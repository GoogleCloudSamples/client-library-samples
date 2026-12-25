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

// [START managedkafka_v1_managedkafka_acl_update]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Updates an Access Control List (ACL) in an Apache Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Kafka cluster resides (for example, 'us-central1').
 * @param {string} clusterId - The ID of the Kafka cluster.
 * @param {string} aclId - The ID of the ACL defining the Kafka resource pattern (for example, 'topic/example-topic' or 'cluster').
 */
async function updateAcl(projectId, locationId, clusterId, aclId) {
  try {
    const aclName = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/acls/${aclId}`;
    const [existingAcl] = await client.getAcl({name: aclName});

    const acl = {
      name: aclName,
      etag: existingAcl.etag,
      aclEntries: [
        {
          principal: 'User:*',
          permissionType: 'ALLOW',
          operation: 'DESCRIBE',
          host: '*',
        },
      ],
    };
    const updateMask = {
      paths: ['acl_entries'],
    };

    const [response] = await client.updateAcl({
      acl,
      updateMask,
    });

    console.log(`Updated ACL: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, aclId=${aclId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: precondition failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, aclId=${aclId}): ${err.message}`);
    } else {
      console.error(`error: updateAcl failed (projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}, aclId=${aclId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateAcl };
// [END managedkafka_v1_managedkafka_acl_update]