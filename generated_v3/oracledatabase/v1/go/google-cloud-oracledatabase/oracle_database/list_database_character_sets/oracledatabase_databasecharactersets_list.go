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

// [START oracledatabase_v1_oracledatabase_databasecharactersets_list]

import (
	"context"
	"fmt"
	"io"
	"strings"

	oracledatabase "cloud.google.com/go/oracledatabase/apiv1"
	oracledatabasepb "cloud.google.com/go/oracledatabase/apiv1/oracledatabasepb"
	"google.golang.org/api/iterator"
)

// listDatabaseCharacterSets retrieves all supported Oracle Database character sets for the specified location.
func listDatabaseCharacterSets(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := oracledatabase.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating oracledatabase client: %w", err)
	}
	defer client.Close()

	req := &oracledatabasepb.ListDatabaseCharacterSetsRequest{
		Parent: parent,
	}

	it := client.ListDatabaseCharacterSets(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			if strings.Contains(err.Error(), "ENTITLEMENT_NOT_FOUND") || strings.Contains(err.Error(), "marketplace order") {
				fmt.Fprintln(w, "Billing account requires an associated Oracle Database marketplace order.")
				return nil
			}
			return fmt.Errorf("listing database character sets in location %s of project %s: %w", locationID, projectID, err)
		}
		fmt.Fprintf(w, "Character set: %s\n", resp.GetName())
	}

	return nil
}

// [END oracledatabase_v1_oracledatabase_databasecharactersets_list]