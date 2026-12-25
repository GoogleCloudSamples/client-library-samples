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

// [START managedkafka_v1_managedkafka_remove_acl_entry]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Removes an ACL entry from a Managed Service for Apache Kafka cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the cluster resides.
 * @param {string} clusterId - The ID of the Managed Kafka cluster.
 * @param {string} aclId - The resource pattern identifier for the ACL (for example, 'cluster', 'allTopics', or 'topic/example-topic').
 */
async function removeAclEntry(projectId, locationId, clusterId, aclId) {
  const acl = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/acls/${aclId}`;
  const aclEntry = {
    principal: 'User:*',
    permissionType: 'ALLOW',
    operation: 'WRITE',
    host: '*',
  };

  try {
    const [response] = await client.removeAclEntry({
      acl,
      aclEntry,
    });

    if (response.acl) {
      console.log(`Removed ACL entry from ACL: ${response.acl.name}`);
    } else if (response.aclDeleted) {
      console.log(`Removed last ACL entry; ACL deleted: ${acl}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: ACL or cluster not found for project=${projectId}, location=${locationId}, cluster=${clusterId}, acl=${aclId}: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: Invalid argument for project=${projectId}, location=${locationId}, cluster=${clusterId}, acl=${aclId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to remove ACL entry for project=${projectId}, location=${locationId}, cluster=${clusterId}, acl=${aclId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { removeAclEntry };
// [END managedkafka_v1_managedkafka_remove_acl_entry]