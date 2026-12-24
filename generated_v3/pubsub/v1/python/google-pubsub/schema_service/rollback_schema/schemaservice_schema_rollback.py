# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START pubsub_v1_schemaservice_rollback_schema]
import sys

import google.api_core.exceptions
from google.cloud import pubsub_v1


def rollback_schema(revision_id: str, project_id: str, schema_id: str) -> None:
    """Rolls back a Cloud Pub/Sub schema to a specified earlier revision.

    Args:
        revision_id: The server-generated revision ID of an earlier revision to
            roll back to (for example, "c7cfa2a8").
        project_id: The Google Cloud project ID.
        schema_id: The identifier of the schema to roll back.
    """
    client = pubsub_v1.SchemaServiceClient()
    name = f"projects/{project_id}/schemas/{schema_id}"

    try:
        response = client.rollback_schema(
            name=name,
            revision_id=revision_id,
        )
        print(f"Rolled back schema: {response.name}")
        print(f"Current revision ID: {response.revision_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to roll back schema {schema_id} in project {project_id} to revision {revision_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END pubsub_v1_schemaservice_rollback_schema]