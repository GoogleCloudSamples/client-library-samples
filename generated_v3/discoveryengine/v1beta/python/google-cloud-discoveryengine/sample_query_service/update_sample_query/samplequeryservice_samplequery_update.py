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

# [START discoveryengine_v1beta_samplequeryservice_samplequery_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.SampleQueryServiceClient()


def update_sample_query(
    project_id: str,
    location_id: str,
    sample_query_set_id: str,
    sample_query_id: str,
) -> None:
    """Use the update_sample_query method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'global').
        sample_query_set_id: The ID of the parent sample query set. Read this
          from an existing sample query set resource.
        sample_query_id: The ID of the sample query to update. Read this from an
          existing sample query resource.
    """
    sample_query_name = (
        f"projects/{project_id}/locations/{location_id}/sampleQuerySets/"
        f"{sample_query_set_id}/sampleQueries/{sample_query_id}"
    )
    sample_query = discoveryengine_v1beta.SampleQuery(
        name=sample_query_name,
        query_entry=discoveryengine_v1beta.SampleQuery.QueryEntry(
            query="updated search query",
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["query_entry"])

    try:
        response = client.update_sample_query(
            sample_query=sample_query,
            update_mask=update_mask,
        )
        print(f"Updated sample query: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateSampleQuery request failed for sample query"
            f" {sample_query_id} in sample query set {sample_query_set_id},"
            f" project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END discoveryengine_v1beta_samplequeryservice_samplequery_update]