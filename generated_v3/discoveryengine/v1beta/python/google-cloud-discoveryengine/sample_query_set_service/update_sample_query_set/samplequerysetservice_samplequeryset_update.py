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

# [START discoveryengine_v1beta_samplequerysetservice_samplequeryset_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.SampleQuerySetServiceClient()


def update_sample_query_set(
    project_id: str, location_id: str, sample_query_set_id: str
) -> None:
    """Updates the display name of an existing sample query set.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'global').
        sample_query_set_id: The identifier of the sample query set to update.
    """
    sample_query_set = discoveryengine_v1beta.SampleQuerySet(
        name=f"projects/{project_id}/locations/{location_id}/sampleQuerySets/{sample_query_set_id}",
        display_name="Updated Sample Query Set",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_sample_query_set(
            sample_query_set=sample_query_set,
            update_mask=update_mask,
        )
        print(f"Updated sample query set: {response.name}")
        print(f"Updated display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update sample query set {sample_query_set_id} in project {project_id} location {location_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_samplequerysetservice_samplequeryset_update]