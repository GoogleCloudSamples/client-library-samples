// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START certificatemanager_v1_certificatemanager_trustconfigs_list]

import (
	"context"
	"fmt"
	"io"

	certificatemanager "cloud.google.com/go/certificatemanager/apiv1"
	"cloud.google.com/go/certificatemanager/apiv1/certificatemanagerpb"
	"google.golang.org/api/iterator"
)

// listTrustConfigs lists trust configurations in the given project and location.
func listTrustConfigs(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := certificatemanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating certificatemanager client: %w", err)
	}
	defer client.Close()

	req := &certificatemanagerpb.ListTrustConfigsRequest{
		Parent: parent,
	}

	it := client.ListTrustConfigs(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing trust configs in project %q and location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Trust config: %s\n", resp.GetName())
	}

	return nil
}

// [END certificatemanager_v1_certificatemanager_trustconfigs_list]